// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="EgressApi.RetrieveExplainAsync"/>.</summary>
public sealed record EgressRetrieveExplainOptions
{
    /// <summary>The <c>host</c> query parameter.</summary>
    public string? Host { get; init; }

    /// <summary>The <c>cidr</c> query parameter.</summary>
    public string? Cidr { get; init; }

    /// <summary>The <c>port</c> query parameter.</summary>
    public int? Port { get; init; }

    /// <summary>The <c>protocol</c> query parameter.</summary>
    public EgressProtocolDto? Protocol { get; init; }

    /// <summary>The <c>harbor_id</c> query parameter.</summary>
    public string? HarborId { get; init; }
}
