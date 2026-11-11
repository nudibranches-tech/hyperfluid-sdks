# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .saml_name_id_format import SamlNameIdFormat, SamlNameIdFormatLiteral


@dataclasses.dataclass(kw_only=True)
class SamlSettings(BaseModel):
    """A SAML 2.0 upstream provider (Microsoft Entra ID, ADFS, Okta…)."""

    idp_entity_id: str
    """The upstream provider's entity ID (Entra: `https://sts.windows.net/<tenant>/`)."""

    signing_certificates: list[str]
    """X.509 certificates the assertions are signed with, as PEM or base64 DER.
    At least one: unsigned assertions are refused. Read back as base64 DER."""

    single_sign_on_service_url: str

    email_attribute: str | None = None
    """Assertion attribute imported as the user's email."""

    first_name_attribute: str | None = None

    last_name_attribute: str | None = None

    name_id_format: SamlNameIdFormat | None = None

    principal_attribute: str | None = None
    """Assertion attribute identifying the user. Absent means the Subject NameID."""

    single_logout_service_url: str | None = None

    sp_entity_id: str | None = None
    """Entity ID presented to the provider. Absent means the organization realm's
    issuer URL (`<keycloak>/realms/<organization>`)."""


class _SamlSettingsParamRequired(t.TypedDict):
    idp_entity_id: str
    """The upstream provider's entity ID (Entra: `https://sts.windows.net/<tenant>/`)."""

    signing_certificates: list[str]
    """X.509 certificates the assertions are signed with, as PEM or base64 DER.
    At least one: unsigned assertions are refused. Read back as base64 DER."""

    single_sign_on_service_url: str


class SamlSettingsParam(_SamlSettingsParamRequired, total=False):
    """The JSON of :class:`SamlSettings` as a dict, keyed by its JSON names: methods take either."""

    email_attribute: str | None
    """Assertion attribute imported as the user's email."""

    first_name_attribute: str | None

    last_name_attribute: str | None

    name_id_format: SamlNameIdFormat | SamlNameIdFormatLiteral | None

    principal_attribute: str | None
    """Assertion attribute identifying the user. Absent means the Subject NameID."""

    single_logout_service_url: str | None

    sp_entity_id: str | None
    """Entity ID presented to the provider. Absent means the organization realm's
    issuer URL (`<keycloak>/realms/<organization>`)."""
