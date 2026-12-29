# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaAuthorizationModeDto(StrEnum):
    """How clients are authorized on the cluster. `grants` is one-way: a cluster never goes back to
    `legacy` (409 `KAFKA_AUTHORIZATION_DOWNGRADE`)."""

    LEGACY = "legacy"
    GRANTS = "grants"


KafkaAuthorizationModeDtoLiteral: t.TypeAlias = t.Literal["legacy", "grants"]
"""The values of :class:`KafkaAuthorizationModeDto`, which arguments take as plain strings too."""
