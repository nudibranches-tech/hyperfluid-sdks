# this file is @generated
import typing as t

from ..serialization import StrEnum


class FlowDirection(StrEnum):
    """The values of `FlowDirection`; others are kept as received."""

    INGRESS = "ingress"
    EGRESS = "egress"


FlowDirectionLiteral: t.TypeAlias = t.Literal["ingress", "egress"]
"""The values of :class:`FlowDirection`, which arguments take as plain strings too."""
