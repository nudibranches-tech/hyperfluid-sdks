# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .describe_proposal_interface_variant import DescribeProposalInterfaceVariant
from .describe_proposal_item_variant import DescribeProposalItemVariant
from .describe_proposal_part_variant import DescribeProposalPartVariant

DescribeProposal: t.TypeAlias = t.Annotated[
    DescribeProposalItemVariant
    | DescribeProposalPartVariant
    | DescribeProposalInterfaceVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "item": DescribeProposalItemVariant,
            "part": DescribeProposalPartVariant,
            "interface": DescribeProposalInterfaceVariant,
        },
    ),
]
"""What keeping a proposal writes.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
