// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsAuditApi.ListDevWorkstationAuditTranscriptAsync"/>.</summary>
public sealed record DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions
{
    /// <summary>
    /// Restrict to one actor. The common review is "what did this person do".
    /// </summary>
    public Guid? Actor { get; init; }

    /// <summary>The <c>start_date</c> query parameter.</summary>
    public DateTimeOffset? StartDate { get; init; }

    /// <summary>The <c>end_date</c> query parameter.</summary>
    public DateTimeOffset? EndDate { get; init; }

    /// <summary>The <c>page</c> query parameter.</summary>
    public long? Page { get; init; }

    /// <summary>The <c>limit</c> query parameter.</summary>
    public long? Limit { get; init; }
}
