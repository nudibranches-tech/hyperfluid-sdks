# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecretType(StrEnum):
    """The type of value stored in the secret."""

    PLAINTEXT = "plaintext"
    JSON = "json"
    OCI_REGISTRY_CONFIG = "oci_registry_config"
    SCM_CREDENTIAL = "scm_credential"


SecretTypeLiteral: t.TypeAlias = t.Literal[
    "plaintext", "json", "oci_registry_config", "scm_credential"
]
"""The values of :class:`SecretType`, which arguments take as plain strings too."""
