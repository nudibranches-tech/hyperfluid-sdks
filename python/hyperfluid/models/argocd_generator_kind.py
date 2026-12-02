# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdGeneratorKind(StrEnum):
    """The values of `ArgocdGeneratorKind`; others are kept as received."""

    APPLICATION_SET = "application_set"
    APP_OF_APPS = "app_of_apps"


ArgocdGeneratorKindLiteral: t.TypeAlias = t.Literal["application_set", "app_of_apps"]
"""The values of :class:`ArgocdGeneratorKind`, which arguments take as plain strings too."""
