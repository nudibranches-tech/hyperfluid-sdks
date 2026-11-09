# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .runner_flavor_dto_c2_variant import (
    RunnerFlavorDtoC2Variant,
    RunnerFlavorDtoC2VariantParam,
)
from .runner_flavor_dto_c3_variant import (
    RunnerFlavorDtoC3Variant,
    RunnerFlavorDtoC3VariantParam,
)
from .runner_flavor_dto_c4_variant import (
    RunnerFlavorDtoC4Variant,
    RunnerFlavorDtoC4VariantParam,
)
from .runner_flavor_dto_c8_variant import (
    RunnerFlavorDtoC8Variant,
    RunnerFlavorDtoC8VariantParam,
)
from .runner_flavor_dto_custom_variant import (
    RunnerFlavorDtoCustomVariant,
    RunnerFlavorDtoCustomVariantParam,
)
from .runner_flavor_dto_l_variant import (
    RunnerFlavorDtoLVariant,
    RunnerFlavorDtoLVariantParam,
)
from .runner_flavor_dto_m_variant import (
    RunnerFlavorDtoMVariant,
    RunnerFlavorDtoMVariantParam,
)
from .runner_flavor_dto_s_variant import (
    RunnerFlavorDtoSVariant,
    RunnerFlavorDtoSVariantParam,
)
from .runner_flavor_dto_xl_variant import (
    RunnerFlavorDtoXlVariant,
    RunnerFlavorDtoXlVariantParam,
)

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

RunnerFlavorDtoParam: t.TypeAlias = (
    RunnerFlavorDtoSVariantParam
    | RunnerFlavorDtoMVariantParam
    | RunnerFlavorDtoLVariantParam
    | RunnerFlavorDtoXlVariantParam
    | RunnerFlavorDtoC2VariantParam
    | RunnerFlavorDtoC3VariantParam
    | RunnerFlavorDtoC4VariantParam
    | RunnerFlavorDtoC8VariantParam
    | RunnerFlavorDtoCustomVariantParam
)
"""The JSON of a :data:`RunnerFlavorDto` variant as a dict, its `kind` naming it: methods take either."""
