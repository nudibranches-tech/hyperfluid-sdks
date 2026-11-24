# this file is @generated
import typing as t

from ..serialization import StrEnum


class TraceKind(StrEnum):
    """The values of `TraceKind`; others are kept as received."""

    ENTRYPOINT = "entrypoint"
    PROPAGATION = "propagation"
    SINK = "sink"


TraceKindLiteral: t.TypeAlias = t.Literal["entrypoint", "propagation", "sink"]
"""The values of :class:`TraceKind`, which arguments take as plain strings too."""
