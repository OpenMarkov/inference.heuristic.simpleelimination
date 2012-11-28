/*
* Copyright 2011 CISIAD, UNED, Spain
*
* Licensed under the European Union Public Licence, version 1.1 (EUPL)
*
* Unless required by applicable law, this code is distributed
* on an "AS IS" basis, WITHOUT WARRANTIES OF ANY KIND.
*/

package org.openmarkov.inference.heuristic.simpleElimination;


import java.util.ArrayList;
import java.util.List;

import javax.swing.event.UndoableEditEvent;

import org.openmarkov.core.exception.CanNotDoEditException;
import org.openmarkov.core.exception.ConstraintViolationException;
import org.openmarkov.core.inference.heuristic.EliminationHeuristic;
import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.ProbNode;
import org.openmarkov.core.model.network.Variable;


/** This heuristic chooses a <code>ProbNode</code> to eliminate. 
 * The rule is: Choose the node with fewer neighbors.
 * @author manuel
 * @author fjdiez */
public class SimpleElimination extends EliminationHeuristic {
	
	/** @param probNet
	 * @param queryVariables */
	public SimpleElimination(ProbNet probNet, 
			List<List<Variable>> queryVariables) {
		super(probNet, queryVariables);
	}

	@Override
	/** This method returns the <code>ProbNode</code> that fulfills the rule 
	 * defined in the heuristic: It chooses the node with less neighbors
	 * @see openmarkov.inference.CanoMoralElimination#getNextNodeToDelete()
	 * @see openmarkov.inference.EliminationHeuristic#getNodeToDelete() */
	public Variable getVariableToDelete() {
		ProbNode bestNode = null;
		boolean foundVariableToEliminate = false;
		Variable variableToEliminate;
		int numNeighborsBestNode = Integer.MAX_VALUE;
		for (int i = variablesToEliminate.size() - 1; i >= 0
				&& !foundVariableToEliminate; i--) {
			List<Variable> array = variablesToEliminate.get(i);
			if (array.size() > 0) {
				for (Variable variable : array) {
					ProbNode node = probNet.getProbNode(variable);
					if (node != null) {
						int numSiblings = node.getNode().getNumSiblings();
						if (numSiblings < numNeighborsBestNode) {
							bestNode = node;
							numNeighborsBestNode = numSiblings;
							foundVariableToEliminate = true;

						}
					}
				}
				
			}
		}
		variableToEliminate = foundVariableToEliminate ? bestNode.getVariable()
				: null;
		return variableToEliminate;
	}

	public void undoableEditWillHappen(UndoableEditEvent event)
			throws ConstraintViolationException, CanNotDoEditException {
	}

	public void undoEditHappened(UndoableEditEvent event) {
		// TODO Auto-generated method stub
		
	}

}
