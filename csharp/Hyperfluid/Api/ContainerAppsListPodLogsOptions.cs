// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ContainerAppsApi.ListPodLogsAsync"/>.</summary>
public sealed record ContainerAppsListPodLogsOptions
{
    /// <summary>
    /// Number of tail lines to start from (default: 100)
    /// </summary>
    public long? TailLines { get; init; }

    /// <summary>
    /// Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false)
    /// </summary>
    public bool? Previous { get; init; }
}
