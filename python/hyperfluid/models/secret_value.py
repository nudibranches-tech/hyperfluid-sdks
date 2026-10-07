# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .secret_value_json_variant import SecretValueJsonVariant
from .secret_value_oci_registry_config_variant import (
    SecretValueOciRegistryConfigVariant,
)
from .secret_value_plaintext_variant import SecretValuePlaintextVariant

SecretValue: t.TypeAlias = t.Annotated[
    SecretValuePlaintextVariant
    | SecretValueJsonVariant
    | SecretValueOciRegistryConfigVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "plaintext": SecretValuePlaintextVariant,
            "json": SecretValueJsonVariant,
            "oci_registry_config": SecretValueOciRegistryConfigVariant,
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
