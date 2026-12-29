# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApproveKafkaRebalanceRequest(BaseModel):
    """The `ApproveKafkaRebalanceRequest` object."""

    request_id: str
    """The id the request answered with."""


class ApproveKafkaRebalanceRequestParam(t.TypedDict):
    """The JSON of :class:`ApproveKafkaRebalanceRequest` as a dict, keyed by its JSON names: methods take either."""

    request_id: str
    """The id the request answered with."""
