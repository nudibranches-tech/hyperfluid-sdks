// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AlertingSettingsApi.ListOrganizationAlertingEventsAsync"/>.</summary>
public sealed record AlertingSettingsListOrganizationAlertingEventsOptions
{
    /// <summary>
    /// Page size, 50 by default and at most 500.
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Id of the last event of the previous page: returns the events older
    /// than it. Omit for the newest ones.
    /// </summary>
    public Guid? Before { get; init; }
}
