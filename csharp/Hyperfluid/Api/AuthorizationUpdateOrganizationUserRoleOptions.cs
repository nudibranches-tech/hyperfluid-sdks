// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AuthorizationApi.UpdateOrganizationUserRoleAsync"/>.</summary>
public sealed record AuthorizationUpdateOrganizationUserRoleOptions
{
    /// <summary>The <c>scope_path</c> query parameter.</summary>
    public string? ScopePath { get; init; }

    /// <summary>The <c>resource_uuid</c> query parameter.</summary>
    public Guid? ResourceUuid { get; init; }

    /// <summary>
    /// Resource family of the bound resource (e.g. <c>secret</c>). Filters the role
    /// bundle to that family so a scoped role grant ("Editor on this secret")
    /// applies only its same-family permissions. Only valid with an exact
    /// <c>scope_path</c>.
    /// </summary>
    public string? ResourceType { get; init; }
}
