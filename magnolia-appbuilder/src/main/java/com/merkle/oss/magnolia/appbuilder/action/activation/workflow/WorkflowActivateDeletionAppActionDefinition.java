package com.merkle.oss.magnolia.appbuilder.action.activation.workflow;

import info.magnolia.icons.MagnoliaIcons;
import info.magnolia.ui.availability.rule.JcrIsDeletedRuleDefinition;
import info.magnolia.ui.contentapp.browser.drop.DropConstraintDefinition;
import info.magnolia.ui.dialog.actions.OpenDialogActionDefinition;

import com.merkle.oss.magnolia.appbuilder.action.AppActionDefinition;
import com.merkle.oss.magnolia.definition.builder.availability.AvailabilityDefinitionBuilder;

public class WorkflowActivateDeletionAppActionDefinition implements AppActionDefinition {

    @Override
    public OpenDialogActionDefinition action(final DropConstraintDefinition dropConstraint) {
        final OpenDialogActionDefinition definition = new OpenDialogActionDefinition();
        definition.setName("activateDeletion");
        definition.setDialogId("workflow-pages:publishDeletion");
        definition.setIcon(MagnoliaIcons.PUBLISH.getCssClass());
        definition.setLabel("actions.activateDeleted");
        definition.setDescription("actions.activateDeleted");
        definition.setSuccessMessage("actions.activateDeleted.successMessage");
        definition.setErrorMessage("actions.activateDeleted.errorMessage");
        definition.setFailureMessage("actions.activateDeleted.failureMessage");
        definition.setAvailability(new AvailabilityDefinitionBuilder()
                .access("editor", "publisher")
                .writePermissionRequired(true)
                .rule(new JcrIsDeletedRuleDefinition())
                .build());
        return definition;
    }

    @Override
    public boolean multiple() {
        return true;
    }
}
