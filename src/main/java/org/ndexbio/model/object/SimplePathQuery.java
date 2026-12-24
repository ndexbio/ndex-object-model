/**
 * Copyright (c) 2013, 2016, The Regents of the University of California, The Cytoscape Consortium
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 *
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * 3. Neither the name of the copyright holder nor the names of its contributors
 *    may be used to endorse or promote products derived from this software
 *    without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 *
 */
package org.ndexbio.model.object;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A query for the part of a network around a set of nodes, or between them. The NDEx server takes
 * it as the request body of its {@code query} and {@code interconnectquery} endpoints and passes it
 * to the NDEx Neighborhood Query service, which runs the query. That service gives the fields their
 * meaning. Its API reference is the full description:
 * <a href="https://github.com/ndexbio/ndex-neighborhood-query-java/blob/develop/docs/api.md">docs/api.md</a>.
 *
 * <p>There are four queries. The endpoint chooses between the first two and the last two, and one
 * field of the query chooses within each pair:
 *
 * <table>
 * <caption>The four queries</caption>
 * <tr><th>Endpoint</th><th>Field</th><th>Query</th><th>Result</th></tr>
 * <tr><td>{@code query}</td><td>{@code directOnly} false</td><td>Neighborhood</td>
 *     <td>Every node within {@code searchDepth} steps of a starting node, and every edge between
 *     two of those nodes</td></tr>
 * <tr><td>{@code query}</td><td>{@code directOnly} true</td><td>Adjacent</td>
 *     <td>The same nodes, with only the edges that were followed to reach them</td></tr>
 * <tr><td>{@code interconnectquery}</td><td>{@code searchDepth} less than 2</td><td>Direct</td>
 *     <td>The starting nodes, and every edge between two of them</td></tr>
 * <tr><td>{@code interconnectquery}</td><td>{@code searchDepth} 2 or more</td><td>Interconnect</td>
 *     <td>The starting nodes, every node that is directly connected to two or more different
 *     starting nodes, and every edge between two of the nodes returned</td></tr>
 * </table>
 *
 * <p>The nodes to start from are given as {@linkplain #getNodeIds() node ids} or as a
 * {@linkplain #getSearchString() search string}, which is looked up in the index of the nodes of the
 * network. The node ids come first: when they are given, the search string is not looked at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SimplePathQuery extends SimpleQuery {

	private int _searchDepth;
	private int _edgeLimit;
	private boolean errorWhenLimitIsOver;
	private boolean directOnly;
	private List<Long> nodeIds;
	
	
	/**
	 * @return the ids of the nodes to start from, or null to start from the nodes that the search
	 *         string finds. An empty list is not the same as null: it starts from no node, and
	 *         the result is a network without nodes.
	 */
	public List<Long> getNodeIds() {
		return nodeIds;
	}

	/**
	 * @param nodeIds the ids of the nodes to start from. See {@link #getNodeIds()}.
	 */
	public void setNodeIds(List<Long> nodeIds) {
		this.nodeIds = nodeIds;
	}

	/**
	 * @param searchDepth the number of steps. See {@link #getSearchDepth()}.
	 */
	public void setSearchDepth(int searchDepth) {
		_searchDepth = searchDepth;
	}
	
	/**
	 * The number of steps, which means something different in each pair of queries.
	 * <ul>
	 * <li>In a neighborhood or adjacent query it is how far from the starting nodes the result
	 *     reaches. With 0, which is the value of a query that does not set it, the Neighborhood
	 *     Query service returns the starting nodes alone.</li>
	 * <li>In a direct or interconnect query it only chooses between the two: less than 2 is a
	 *     direct query, 2 or more is an interconnect query. A number above 2 does not reach
	 *     further than 2 does.</li>
	 * </ul>
	 *
	 * @return the number of steps.
	 */
	public int getSearchDepth() {
		return _searchDepth;
	}

	/**
	 * @return the largest number of edges a result may have. A value less than 1 means no limit.
	 *         What happens to a query that finds more is up to {@link #getErrorWhenLimitIsOver()}.
	 */
	public int getEdgeLimit() {
		return _edgeLimit;
	}

	/**
	 * 
	 * @param edgeLimit  value less than 1 means no limit.
	 */
	public void setEdgeLimit(int edgeLimit) {
		this._edgeLimit = edgeLimit;
	}

	/**
	 * What happens to a query that finds more edges than the {@linkplain #getEdgeLimit() edge limit}.
	 * <ul>
	 * <li>false: the result is cut down to the limit and is a complete network. It has the
	 *     network attribute {@code EdgeLimitExceeded}.</li>
	 * <li>true: the result stops early and ends with a failed status, whose error is
	 *     {@code EdgeLimitExceeded}.</li>
	 * </ul>
	 * The HTTP status of the response does not tell the two apart: it is the same either way. A
	 * result has to be checked by its last element, the status, not by the HTTP status.
	 *
	 * @return whether passing the edge limit fails the query.
	 */
	public boolean getErrorWhenLimitIsOver() {
		return errorWhenLimitIsOver;
	}
	
	/**
	 * @param errorWhenLimitIsOver whether passing the edge limit fails the query. See
	 *        {@link #getErrorWhenLimitIsOver()}.
	 */
	public void    setErrorWhenLimitIsOver(boolean errorWhenLimitIsOver) {
		this.errorWhenLimitIsOver = errorWhenLimitIsOver;
	}

	/**
	 * @return true for the adjacent query, false for the neighborhood query. The two return the
	 *         same nodes. The adjacent query returns only the edges that were followed to reach
	 *         them, the neighborhood query every edge between two of them. A direct or
	 *         interconnect query does not look at this field.
	 */
	public boolean getDirectOnly() {
		return directOnly;
	}

	/**
	 * @param directOnly true for the adjacent query. See {@link #getDirectOnly()}.
	 */
	public void setDirectOnly(boolean directOnly) {
		this.directOnly = directOnly;
	}

}
