// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsApi.DeleteDevWorkstationAsync"/>.</summary>
public sealed record DevWorkstationsDeleteDevWorkstationOptions
{
    /// <summary>
    /// Delete the workstation without taking the final restore point of its workspace
    /// (ADR-0063 D9). The workspace is lost with the workstation. Audited. Defaults to <c>false</c>.
    /// </summary>
    public bool? SkipFinalBackup { get; init; }
}
