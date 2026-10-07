# this file is @generated
import typing as t

from ..serialization import StrEnum


class TopDimension(StrEnum):
    """Grouping dimension for `GET .../bifrost/top` (ADR-0022).

    `Tier` is NOT a LogsQL grouping field — Bifrost events carry no
    `sensitivity_tier` (classification lives in Console/Vauban, not Bifrost).
    The inbound handler serves it by running the `Table` grouping and joining
    each table's tier from `table_classifications_service` at read time (see
    `handlers::monitoring::bifrost::get_bifrost_top`), which is why the
    domain-level [`super::ports::BifrostConsumptionService::top`] method takes
    the narrower [`TopGroupBy`] instead of this wire enum."""

    TABLE = "table"
    PRINCIPAL = "principal"
    PROTOCOL = "protocol"
    TIER = "tier"


TopDimensionLiteral: t.TypeAlias = t.Literal["table", "principal", "protocol", "tier"]
"""The values of :class:`TopDimension`, which arguments take as plain strings too."""
