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

import java.util.Set;
import java.util.TreeSet;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A {@link SimplePathQuery} with a set of aspect names. It is the class the {@code query} and
 * {@code interconnectquery} endpoints of the NDEx server read their request body into.
 */
@JsonIgnoreProperties(ignoreUnknown = true)

public class CXSimplePathQuery extends SimplePathQuery {

	private Set<String> aspects;
	public CXSimplePathQuery() {
		aspects = new TreeSet<>();
	}

	/**
	 * Not used by a query. The NDEx server does not read the aspect names, and the NDEx
	 * Neighborhood Query service, which runs the query, does not know the field. A query that
	 * sets it gets the result it would get without it: which aspects are in a result is not
	 * something a caller chooses.
	 *
	 * @return the aspect names that were given, or an empty set.
	 */
	public Set<String> getAspects() {
		return aspects;
	}

	/**
	 * @param aspects aspect names. They have no effect on a query. See {@link #getAspects()}.
	 */
	public void setAspects(Set<String> aspects) {
		this.aspects = aspects;
	}

}
