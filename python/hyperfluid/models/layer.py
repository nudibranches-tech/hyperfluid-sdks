# this file is @generated
import typing as t

from ..serialization import StrEnum


class Layer(StrEnum):
    """What an approval covers (ADR-0060 D7): the Spec layers bind to the hash of the items a Change
    touches in a node, `code` to the commit, `plan` to the Plan's hash."""

    FUNCTIONAL = "functional"
    TECHNICAL = "technical"
    INFRA = "infra"
    CODE = "code"
    PLAN = "plan"


LayerLiteral: t.TypeAlias = t.Literal[
    "functional", "technical", "infra", "code", "plan"
]
"""The values of :class:`Layer`, which arguments take as plain strings too."""
