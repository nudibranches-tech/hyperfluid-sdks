# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .kafka_grant_dto import KafkaGrantDto, KafkaGrantDtoParam


@dataclasses.dataclass(kw_only=True)
class CreateKafkaHfAccessRequest(BaseModel):
    """The `CreateKafkaHfAccessRequest` object."""

    client_id: UUID
    """An application client of this Kafka service."""

    name: str
    """A DNS label of at most 63 characters that does not start with `sys-`."""

    full_access: bool | None | Unset = UNSET
    """Every operation on every non-reserved topic, group and transactional id."""

    grants: t.Sequence[KafkaGrantDto | KafkaGrantDtoParam] | None = None
    """Up to 100 grants. Platform-internal topics and groups are refused."""


class _CreateKafkaHfAccessRequestParamRequired(t.TypedDict):
    client_id: UUID
    """An application client of this Kafka service."""

    name: str
    """A DNS label of at most 63 characters that does not start with `sys-`."""


class CreateKafkaHfAccessRequestParam(
    _CreateKafkaHfAccessRequestParamRequired, total=False
):
    """The JSON of :class:`CreateKafkaHfAccessRequest` as a dict, keyed by its JSON names: methods take either."""

    full_access: bool | None
    """Every operation on every non-reserved topic, group and transactional id."""

    grants: t.Sequence[KafkaGrantDto | KafkaGrantDtoParam]
    """Up to 100 grants. Platform-internal topics and groups are refused."""
