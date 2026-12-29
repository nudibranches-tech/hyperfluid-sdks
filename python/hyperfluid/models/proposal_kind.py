# this file is @generated
import typing as t

from ..serialization import StrEnum


class ProposalKind(StrEnum):
    """What a proposal is about: the Spec's behaviour, or how its Screens look, are laid out, flow and
    read."""

    SPEC = "spec"
    SCREEN = "screen"


ProposalKindLiteral: t.TypeAlias = t.Literal["spec", "screen"]
"""The values of :class:`ProposalKind`, which arguments take as plain strings too."""
