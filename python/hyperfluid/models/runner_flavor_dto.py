# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .runner_flavor_dto_c2_variant import RunnerFlavorDtoC2Variant
from .runner_flavor_dto_c3_variant import RunnerFlavorDtoC3Variant
from .runner_flavor_dto_c4_variant import RunnerFlavorDtoC4Variant
from .runner_flavor_dto_c8_variant import RunnerFlavorDtoC8Variant
from .runner_flavor_dto_custom_variant import RunnerFlavorDtoCustomVariant
from .runner_flavor_dto_l_variant import RunnerFlavorDtoLVariant
from .runner_flavor_dto_m_variant import RunnerFlavorDtoMVariant
from .runner_flavor_dto_s_variant import RunnerFlavorDtoSVariant
from .runner_flavor_dto_xl_variant import RunnerFlavorDtoXlVariant

RunnerFlavorDto: t.TypeAlias = t.Annotated[
    RunnerFlavorDtoSVariant
    | RunnerFlavorDtoMVariant
    | RunnerFlavorDtoLVariant
    | RunnerFlavorDtoXlVariant
    | RunnerFlavorDtoC2Variant
    | RunnerFlavorDtoC3Variant
    | RunnerFlavorDtoC4Variant
    | RunnerFlavorDtoC8Variant
    | RunnerFlavorDtoCustomVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "s": RunnerFlavorDtoSVariant,
            "m": RunnerFlavorDtoMVariant,
            "l": RunnerFlavorDtoLVariant,
            "xl": RunnerFlavorDtoXlVariant,
            "c2": RunnerFlavorDtoC2Variant,
            "c3": RunnerFlavorDtoC3Variant,
            "c4": RunnerFlavorDtoC4Variant,
            "c8": RunnerFlavorDtoC8Variant,
            "custom": RunnerFlavorDtoCustomVariant,
        },
    ),
]
"""A runner's size: one of the named rungs, or `custom` with explicit
quantities. The named rungs' cpu/memory/disk are published by
`GET /api/v1/ci/runner-flavors`, together with the bounds a custom size
must fit in.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
