# this file is @generated
import typing as t

from ..serialization import StrEnum


class BudgetAuthor(StrEnum):
    """Who set a ceiling, and therefore who may change it."""

    PLATFORM = "platform"
    ORGANIZATION = "organization"


BudgetAuthorLiteral: t.TypeAlias = t.Literal["platform", "organization"]
"""The values of :class:`BudgetAuthor`, which arguments take as plain strings too."""
