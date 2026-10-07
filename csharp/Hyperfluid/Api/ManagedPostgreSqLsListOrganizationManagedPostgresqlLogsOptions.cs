// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ManagedPostgreSqLsApi.ListOrganizationManagedPostgresqlLogsAsync"/>.</summary>
public sealed record ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions
{
    /// <summary>
    /// Number of recent log lines to include before streaming live output. Defaults to 100.
    /// </summary>
    public long? TailLines { get; init; }

    /// <summary>
    /// Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response.
    /// </summary>
    public bool? Follow { get; init; }
}
