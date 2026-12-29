# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class McpLimits(BaseModel):
    """Limits an entry or a server declares. An absent field is inherited."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "argument_bytes": "argumentBytes",
        "call_duration_seconds": "callDurationSeconds",
        "in_flight_per_key": "inFlightPerKey",
        "in_flight_per_organization": "inFlightPerOrganization",
        "in_flight_per_server": "inFlightPerServer",
        "result_bytes": "resultBytes",
    }

    argument_bytes: int | None = None

    call_duration_seconds: int | None = None

    in_flight_per_key: int | None = None

    in_flight_per_organization: int | None = None

    in_flight_per_server: int | None = None
    """Calls in flight on this server for one organization."""

    result_bytes: int | None = None


class McpLimitsParam(t.TypedDict, total=False):
    """The JSON of :class:`McpLimits` as a dict, keyed by its JSON names: methods take either."""

    argumentBytes: int | None

    callDurationSeconds: int | None

    inFlightPerKey: int | None

    inFlightPerOrganization: int | None

    inFlightPerServer: int | None
    """Calls in flight on this server for one organization."""

    resultBytes: int | None
