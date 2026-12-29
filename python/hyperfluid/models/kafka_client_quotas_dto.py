# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaClientQuotasDto(BaseModel):
    """The `KafkaClientQuotasDto` object."""

    consumer_byte_rate: int | None = None
    """Bytes per second a client may consume."""

    producer_byte_rate: int | None = None
    """Bytes per second a client may produce."""

    request_percentage: int | None = None
    """Share of the broker request handling time, in percent (1 to 1000)."""


class KafkaClientQuotasDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`KafkaClientQuotasDto` as a dict, keyed by its JSON names: methods take either."""

    consumer_byte_rate: int | None
    """Bytes per second a client may consume."""

    producer_byte_rate: int | None
    """Bytes per second a client may produce."""

    request_percentage: int | None
    """Share of the broker request handling time, in percent (1 to 1000)."""
