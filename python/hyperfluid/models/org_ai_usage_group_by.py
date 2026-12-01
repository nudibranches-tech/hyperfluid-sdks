# this file is @generated
import typing as t

from ..serialization import StrEnum


class OrgAiUsageGroupBy(StrEnum):
    """What an organization's usage is split on."""

    MODEL = "model"
    PRINCIPAL = "principal"


OrgAiUsageGroupByLiteral: t.TypeAlias = t.Literal["model", "principal"]
"""The values of :class:`OrgAiUsageGroupBy`, which arguments take as plain strings too."""
