// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AuthorizationApi.ListOrganizationAccessAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record AuthorizationListOrganizationAccessOptions
{
    /// <summary>
    /// The resource's path in the org tree (e.g. a harbor slug <c>team-a</c>).
    /// </summary>
    public required string ScopePath { get; init; }

    /// <summary>
    /// When <c>true</c>, also return the bindings that reach this resource through
    /// inheritance (org-wide, ancestor folders, covering wildcards), each flagged
    /// <c>inherited</c> — the GCP/Azure "inherited from a parent" rows. Defaults to
    /// <c>false</c>, returning only the bindings attached to exactly this path.
    /// </summary>
    public bool? IncludeInherited { get; init; }

    /// <summary>
    /// When <c>true</c>, also return the bindings attached beneath this path
    /// (<c>scope_path/...</c>, wildcard patterns included). Defaults to <c>false</c>.
    /// </summary>
    public bool? IncludeDescendants { get; init; }
}
