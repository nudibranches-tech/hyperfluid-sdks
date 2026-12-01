// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="NetworkMapApi.RetrieveAsync"/>.</summary>
public sealed record NetworkMapRetrieveOptions
{
    /// <summary>
    /// Edges seen within this many seconds. Default 30 days; from 60 seconds to
    /// the retention (90 days), anything else is a 400.
    /// </summary>
    public long? SinceSecs { get; init; }

    /// <summary>The <c>direction</c> query parameter.</summary>
    public NetworkDirection? Direction { get; init; }

    /// <summary>The <c>verdict</c> query parameter.</summary>
    public NetworkVerdict? Verdict { get; init; }

    /// <summary>
    /// Only the edges with an external peer at one end.
    /// </summary>
    public bool? ExternalOnly { get; init; }

    /// <summary>
    /// Only the edges of this resource (with <c>resource_name</c>): its kind, as the
    /// nodes name it (<c>ContainerApp</c>, <c>ManagedPostgreSQL</c>, <c>HfVirtualMachine</c>…).
    /// </summary>
    public string? ResourceKind { get; init; }

    /// <summary>The <c>resource_name</c> query parameter.</summary>
    public string? ResourceName { get; init; }

    /// <summary>
    /// Adds the declared links that no observed edge matches, as edges with
    /// <c>observed: false</c>. Default <c>false</c>. Honoured only for a caller who holds
    /// <c>ServiceLinkRead</c> on the environment, and only without <c>verdict</c> or
    /// <c>external_only</c>, and with <c>direction</c> unset or <c>internal</c>.
    /// </summary>
    public bool? IncludeDeclared { get; init; }
}
