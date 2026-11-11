# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .saml_name_id_format import SamlNameIdFormat


@dataclasses.dataclass(kw_only=True)
class SamlMetadata(BaseModel):
    """What a SAML metadata document says about the provider, to prefill a form."""

    signing_certificates: list[str]
    """Base64 DER bodies."""

    idp_entity_id: str | None = None

    name_id_format: SamlNameIdFormat | None = None

    single_logout_service_url: str | None = None

    single_sign_on_service_url: str | None = None
