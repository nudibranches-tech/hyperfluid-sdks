// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="VirtualMachinesApi.ListAsync"/>.</summary>
public sealed record VirtualMachinesListOptions
{
    /// <summary>
    /// Zero-based page index. Absent or omitted defaults to the first page.
    /// </summary>
    public long? Page { get; init; }

    /// <summary>
    /// Page size, clamped to <c>[1, 200]</c>. Absent defaults to 50.
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Case-insensitive substring match on the virtual machine name. Absent
    /// matches every name.
    /// </summary>
    public string? Search { get; init; }
}
