// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="SuperDataAccessHandlersApi.RetrieveOrgDataDockDataAccessEffectiveAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions
{
    /// <summary>
    /// Trino catalog name.
    /// </summary>
    public required string Catalog { get; init; }

    /// <summary>
    /// Schema name inside the catalog.
    /// </summary>
    public required string Schema { get; init; }

    /// <summary>
    /// Table name inside the schema.
    /// </summary>
    public required string Table { get; init; }
}
