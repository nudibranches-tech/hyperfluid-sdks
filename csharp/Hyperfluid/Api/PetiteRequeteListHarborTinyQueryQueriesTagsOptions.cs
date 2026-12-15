// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PetiteRequeteApi.ListHarborTinyQueryQueriesTagsAsync"/>.</summary>
public sealed record PetiteRequeteListHarborTinyQueryQueriesTagsOptions
{
    /// <summary>
    /// The list's view: true for the scheduled queries' tags, false for the unscheduled ones'. Absent: both.
    /// </summary>
    public bool? Scheduled { get; init; }
}
