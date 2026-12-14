# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sign_up_mode import SignUpMode, SignUpModeLiteral


@dataclasses.dataclass(kw_only=True)
class SignUpSpec(BaseModel):
    """The `SignUpSpec` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "allowed_email_domains": "allowedEmailDomains",
    }

    allowed_email_domains: list[str] | None = None
    """Only these email domains may sign up. Empty = any."""

    mode: SignUpMode | None = None


class SignUpSpecParam(t.TypedDict, total=False):
    """The JSON of :class:`SignUpSpec` as a dict, keyed by its JSON names: methods take either."""

    allowedEmailDomains: list[str]
    """Only these email domains may sign up. Empty = any."""

    mode: SignUpMode | SignUpModeLiteral | None
