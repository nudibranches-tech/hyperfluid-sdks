# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdVersionWarning(StrEnum):
    """The values of `ArgocdVersionWarning`; others are kept as received."""

    IGNORE_APPLICATION_DIFFERENCES_BROKEN = "ignore_application_differences_broken"


ArgocdVersionWarningLiteral: t.TypeAlias = t.Literal[
    "ignore_application_differences_broken"
]
"""The values of :class:`ArgocdVersionWarning`, which arguments take as plain strings too."""
