# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .audit_credential_api_key_variant import AuditCredentialApiKeyVariant
from .audit_credential_service_account_variant import (
    AuditCredentialServiceAccountVariant,
)

AuditCredential: t.TypeAlias = t.Annotated[
    AuditCredentialApiKeyVariant
    | AuditCredentialServiceAccountVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "api_key": AuditCredentialApiKeyVariant,
            "service_account": AuditCredentialServiceAccountVariant,
        },
    ),
]
"""Whose credential made the call. The console resolves the organization and
the actor from it.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
