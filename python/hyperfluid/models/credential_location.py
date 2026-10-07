# this file is @generated
import typing as t

from ..serialization import StrEnum


class CredentialLocation(StrEnum):
    """Where a credential a detail row describes actually lives — the three forms
    `hf_lib_domain_pipeline::models::api_key::ApiKey` can take in the document."""

    SECRET = "secret"
    ENV = "env"
    LITERAL = "literal"


CredentialLocationLiteral: t.TypeAlias = t.Literal["secret", "env", "literal"]
"""The values of :class:`CredentialLocation`, which arguments take as plain strings too."""
