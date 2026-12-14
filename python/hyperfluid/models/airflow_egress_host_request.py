# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AirflowEgressHostRequest(BaseModel):
    """One custom egress host: a public host name or IP literal, and the TCP
    ports task pods may open to it."""

    host: str
    """A public host name or a public IP literal, without scheme, user, port
    or path. Wildcards are refused."""

    ports: list[int]
    """1 to 5 distinct TCP ports (1-65535), no ranges."""


class AirflowEgressHostRequestParam(t.TypedDict):
    """The JSON of :class:`AirflowEgressHostRequest` as a dict, keyed by its JSON names: methods take either."""

    host: str
    """A public host name or a public IP literal, without scheme, user, port
    or path. Wildcards are refused."""

    ports: list[int]
    """1 to 5 distinct TCP ports (1-65535), no ranges."""
