# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .custom_domain_tls_mode_input import (
        CustomDomainTlsModeInput,
        CustomDomainTlsModeInputLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class CustomDomainInput(BaseModel):
    """The `CustomDomainInput` object."""

    fqdn: str
    """FQDN to expose, e.g. `app.acme.com`."""

    tls_mode: CustomDomainTlsModeInput | CustomDomainTlsModeInputLiteral

    tls_secret_name: str | None | Unset = UNSET
    """Required when `tls_mode == "secret"`; ignored otherwise."""


class _CustomDomainInputParamRequired(t.TypedDict):
    fqdn: str
    """FQDN to expose, e.g. `app.acme.com`."""

    tls_mode: CustomDomainTlsModeInput | CustomDomainTlsModeInputLiteral


class CustomDomainInputParam(_CustomDomainInputParamRequired, total=False):
    """The JSON of :class:`CustomDomainInput` as a dict, keyed by its JSON names: methods take either."""

    tls_secret_name: str | None
    """Required when `tls_mode == "secret"`; ignored otherwise."""
