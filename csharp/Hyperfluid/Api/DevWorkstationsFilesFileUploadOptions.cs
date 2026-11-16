// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsFilesFileApi.UploadAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record DevWorkstationsFilesFileUploadOptions
{
    /// <summary>
    /// Repo-relative path the file is written to (its name included).
    /// </summary>
    public required string Path { get; init; }

    /// <summary>
    /// Clone directory <c>path</c> is relative to. Absent = the primary repository.
    /// </summary>
    public string? Repo { get; init; }

    /// <summary>
    /// Replace the file when one is already there. Off by default: anything at
    /// <c>path</c> is then a 409.
    /// </summary>
    public bool? Overwrite { get; init; }
}
