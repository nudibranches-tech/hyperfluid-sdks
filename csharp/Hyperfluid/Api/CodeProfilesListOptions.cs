// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="CodeProfilesApi.ListAsync"/>.</summary>
public sealed record CodeProfilesListOptions
{
    /// <summary>
    /// Also list the profiles a platform feature keeps in sync itself
    /// (<c>managed_by</c>); they stay out of the list, and so of the profile
    /// pickers, otherwise.
    /// </summary>
    public bool? IncludeManaged { get; init; }
}
