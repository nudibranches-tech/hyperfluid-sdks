// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AuthorizationApi.ListRolesAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record AuthorizationListRolesOptions
{
    /// <summary>
    /// Case-insensitive substring filter on the role name.
    /// </summary>
    public string? Name { get; init; }

    /// <summary>The <c>organization_id</c> query parameter.</summary>
    public required Guid OrganizationId { get; init; }
}
