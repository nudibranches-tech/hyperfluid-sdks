// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsScmApi.ListDevScmRepositoriesAsync"/>.</summary>
public sealed record DevWorkstationsScmListDevScmRepositoriesOptions
{
    /// <summary>
    /// Case-insensitive substring filter. A repository matches on its
    /// <c>full_name</c>, and on GitLab also on its display name, which the path is
    /// only a slug of (<c>Billing Service</c> lives at <c>acme/billing-service</c>).
    /// </summary>
    public string? Q { get; init; }
}
