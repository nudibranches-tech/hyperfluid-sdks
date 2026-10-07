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
    /// <remarks>
    /// The forge sees it: GitLab searches its whole project list server-side,
    /// and GitHub — whose listing is affiliation-scoped and has no server-side
    /// search that keeps that scope — is walked page by page until the matches
    /// are found. Without that, a needle applied only to the first 100 rows
    /// answered "no matches" for any repository outside the 100 most recently
    /// active ones, and the picker is a closed list with no way to type the path
    /// in by hand.
    /// </remarks>
    public string? Q { get; init; }
}
