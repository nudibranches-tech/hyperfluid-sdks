# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .argocd_project_warning_cluster_resources_allowed_variant import (
    ArgocdProjectWarningClusterResourcesAllowedVariant,
)
from .argocd_project_warning_destination_outside_environments_variant import (
    ArgocdProjectWarningDestinationOutsideEnvironmentsVariant,
)
from .argocd_project_warning_project_unreadable_variant import (
    ArgocdProjectWarningProjectUnreadableVariant,
)

ArgocdProjectWarning: t.TypeAlias = t.Annotated[
    ArgocdProjectWarningDestinationOutsideEnvironmentsVariant
    | ArgocdProjectWarningClusterResourcesAllowedVariant
    | ArgocdProjectWarningProjectUnreadableVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "destination_outside_environments": ArgocdProjectWarningDestinationOutsideEnvironmentsVariant,
            "cluster_resources_allowed": ArgocdProjectWarningClusterResourcesAllowedVariant,
            "project_unreadable": ArgocdProjectWarningProjectUnreadableVariant,
        },
    ),
]
"""What the AppProject check found beyond the org's environments.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
