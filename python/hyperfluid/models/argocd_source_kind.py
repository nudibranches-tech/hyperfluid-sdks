# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdSourceKind(StrEnum):
    """The values of `ArgocdSourceKind`; others are kept as received."""

    GIT = "git"
    HELM = "helm"
    OCI = "oci"


ArgocdSourceKindLiteral: t.TypeAlias = t.Literal["git", "helm", "oci"]
"""The values of :class:`ArgocdSourceKind`, which arguments take as plain strings too."""
