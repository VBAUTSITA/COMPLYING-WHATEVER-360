import { Pipe, PipeTransform } from '@angular/core';

/** Renders a typed record field by key, used to drive column-config tables. */
@Pipe({ name: 'fieldValue', standalone: true })
export class FieldValuePipe implements PipeTransform {
  transform<T, K extends keyof T>(row: T, key: K): string {
    const value = row[key];
    return value === null || value === undefined ? '' : String(value);
  }
}
