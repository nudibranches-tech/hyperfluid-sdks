// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi.ListDataDockDataContainersAsync"/>.</summary>
public sealed record CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
{
    /// <summary>
    /// Filter by exact data container name (names are unique within a data dock).
    /// </summary>
    public string? Name { get; init; }
}
