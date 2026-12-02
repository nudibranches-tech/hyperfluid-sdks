# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdRevisionLockedReason(StrEnum):
    """The values of `ArgocdRevisionLockedReason`; others are kept as received."""

    MULTI_SOURCE = "multi_source"
    SOURCE_HYDRATOR = "source_hydrator"


ArgocdRevisionLockedReasonLiteral: t.TypeAlias = t.Literal[
    "multi_source", "source_hydrator"
]
"""The values of :class:`ArgocdRevisionLockedReason`, which arguments take as plain strings too."""
