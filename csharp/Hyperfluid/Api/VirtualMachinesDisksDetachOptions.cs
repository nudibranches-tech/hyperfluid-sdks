// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="VirtualMachinesDisksApi.DetachAsync"/>.</summary>
public sealed record VirtualMachinesDisksDetachOptions
{
    /// <summary>
    /// Why the disk of a desktop that is not yours is detached (1 to 500
    /// characters). Required when the virtual machine is a desktop and the
    /// caller is not its owner, where the change is break-glass (ADR-0078,
    /// C-BG-1) and is audited with it; ignored otherwise.
    /// </summary>
    public string? Reason { get; init; }

    /// <summary>
    /// <c>restart</c> (absent) stages the detach until the next restart; <c>now</c>
    /// detaches it from a running guest at once and applies every other
    /// pending data-disk change with it.
    /// </summary>
    public DiskApplyMode? Apply { get; init; }
}
