# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdReadOnlyReason(StrEnum):
    """The values of `ArgocdReadOnlyReason`; others are kept as received."""

    RESOURCES_OUTSIDE_ENVIRONMENT = "resources_outside_environment"


ArgocdReadOnlyReasonLiteral: t.TypeAlias = t.Literal["resources_outside_environment"]
"""The values of :class:`ArgocdReadOnlyReason`, which arguments take as plain strings too."""
