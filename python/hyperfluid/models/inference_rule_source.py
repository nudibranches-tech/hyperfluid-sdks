# this file is @generated
import typing as t

from ..serialization import StrEnum


class InferenceRuleSource(StrEnum):
    """Where a rule's value comes from."""

    BUILT_IN = "built_in"
    PLATFORM = "platform"
    ORGANIZATION = "organization"


InferenceRuleSourceLiteral: t.TypeAlias = t.Literal[
    "built_in", "platform", "organization"
]
"""The values of :class:`InferenceRuleSource`, which arguments take as plain strings too."""
