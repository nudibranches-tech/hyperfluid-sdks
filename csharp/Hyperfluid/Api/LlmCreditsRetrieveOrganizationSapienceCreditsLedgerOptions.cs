// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="LlmCreditsApi.RetrieveOrganizationSapienceCreditsLedgerAsync"/>.</summary>
public sealed record LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions
{
    /// <summary>The <c>limit</c> query parameter.</summary>
    public long? Limit { get; init; }

    /// <summary>The <c>offset</c> query parameter.</summary>
    public long? Offset { get; init; }

    /// <summary>
    /// Column to order by. Absent keeps the default, newest line first
    /// (<c>created_at</c> descending).
    /// </summary>
    public CreditLedgerSort? Sort { get; init; }

    /// <summary>
    /// Sort direction; ignored when <c>sort</c> is absent. Defaults to <c>asc</c>.
    /// </summary>
    public SortDir? Dir { get; init; }
}
