# this file is @generated
import typing as t

from ..serialization import StrEnum


class AirflowNodeTier(StrEnum):
    """Predefined resource tiers for the Airflow api-server/scheduler/dag-processor/
    triggerer pods. Memory request and limit are always equal."""

    MICRO = "micro"
    SMALL = "small"
    MEDIUM = "medium"
    LARGE = "large"


AirflowNodeTierLiteral: t.TypeAlias = t.Literal["micro", "small", "medium", "large"]
"""The values of :class:`AirflowNodeTier`, which arguments take as plain strings too."""
