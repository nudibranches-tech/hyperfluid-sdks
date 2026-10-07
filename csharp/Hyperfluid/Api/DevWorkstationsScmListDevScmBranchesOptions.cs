// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsScmApi.ListDevScmBranchesAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record DevWorkstationsScmListDevScmBranchesOptions
{
    /// <summary>
    /// Full repository path as returned in <c>full_name</c>: <c>owner/name</c> on GitHub,
    /// <c>group/project</c> or <c>group/subgroup/project</c> on GitLab.
    /// </summary>
    public required string Repo { get; init; }
}
