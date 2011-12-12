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

import javax.swing.event.UndoableEditEvent;

import org.openmarkov.core.action.PNUndoableEditEvent;
import org.openmarkov.core.exception.CanNotDoEditException;
import org.openmarkov.core.exception.ConstraintViolationException;
import org.openmarkov.core.inference.heuristic.EliminationHeuristic;
import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.Variable;

public class SimpleEliminationID extends EliminationHeuristic {

	// Attributes
	/** <code>ArrayList</code> of <code>ArrayList</code> of 
	 * <code>Variable</code>s. */
    private ArrayList<ArrayList<Variable>> setOfSetsOfVariables;
    
    // Constructor
    /** @param markovNet <code>MarkovNet</code>. */
    public SimpleEliminationID(ProbNet markovNet) {
        super(markovNet, markovNet.getChanceAndDecisionVariables());
        setOfSetsOfVariables = null;
    } 
    
    // Methods
    /** Copy the order received in inverser order ( = elimination order) to an
     * internal structure.
     * @param order <code>ArrayList</code> of <code>ArrayList</code> of 
     * <code>Variable</code> */
    public void setPartialOrder(ArrayList<ArrayList<Variable>> order) {
    	setOfSetsOfVariables = new ArrayList<ArrayList<Variable>>();
    	int numSets = order.size();
    	for(int i = numSets - 1; i >= 0; i--) {
    		setOfSetsOfVariables.add(order.get(i));
    	}
    }
    	
    @Override
    /** @return A variable choosed randomly between the remaining ones in the 
     *  partial order */
    public Variable getVariableToDelete() {
        Variable variable = null;
        for (ArrayList<Variable> array : setOfSetsOfVariables) {
            if (array.size() > 0) {
                variable = array.get(0);
                return variable;
            }
        }
        return null;
    }

    public void undoableEditHappened(UndoableEditEvent event) {
        Variable removedVariable = getEventVariable(event);
        for (ArrayList<Variable> array : setOfSetsOfVariables) {
            if (array.size() > 0) {
                if (array.contains(removedVariable)) {
                    array.remove(removedVariable);
                    break;
                }
            }
        }
    }
    
	public void undoableEditWillHappen(PNUndoableEditEvent event)
			throws ConstraintViolationException, CanNotDoEditException {
	}

	public void undoEditHappened(PNUndoableEditEvent event) {
	}

    public String toString() {
    	StringBuffer buffer = new StringBuffer("\n" + "Elimination order: ");
    	for (ArrayList<Variable> array : setOfSetsOfVariables) {
    		buffer.append(array);
    	}
    	return buffer.toString();
    }

}
