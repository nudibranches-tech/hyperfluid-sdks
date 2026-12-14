// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="UserPoolsOrganizationsMembersApi.ListAsync"/>.</summary>
public sealed record UserPoolsOrganizationsMembersListOptions
{
    /// <summary>The <c>search</c> query parameter.</summary>
    public string? Search { get; init; }

    /// <summary>The <c>first</c> query parameter.</summary>
    public int? First { get; init; }

    /// <summary>The <c>max</c> query parameter.</summary>
    public int? Max { get; init; }
}
